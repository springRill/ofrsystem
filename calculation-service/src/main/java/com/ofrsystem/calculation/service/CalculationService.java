package com.ofrsystem.calculation.service;

import com.ofrsystem.calculation.cache.RedisCache;
import com.ofrsystem.calculation.config.CalculationProperties;
import com.ofrsystem.calculation.model.Candidate;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

@Service
public class CalculationService {

    private final RedisCache redisCache;

    private final CalculationProperties calculationProperties;

    public CalculationService(RedisCache redisCache, CalculationProperties calculationProperties) {
        this.redisCache = redisCache;
        this.calculationProperties = calculationProperties;
    }

    public Integer calculate(Candidate candidate) {
        try {
            StandardEvaluationContext context = new StandardEvaluationContext();

            context.setVariable("candidate_skill", candidate.skill());
            context.setVariable("candidate_years_experience", candidate.yearsExperience());
            context.setVariable("candidate_current_salary", candidate.currentSalary());

            context.setVariable("coefficient_grade_base", calculationProperties.getCoefficients().getCoefficientGradeBase());
            context.setVariable("coefficient_year_experience", calculationProperties.getCoefficients().getCoefficientYearExperience());
            context.setVariable("coefficient_current_salary", calculationProperties.getCoefficients().getCoefficientCurrentSalary());
            addCachedCalculationsContext(context);

            ExpressionParser parser = new SpelExpressionParser();
            Double offerSalary = parser.parseExpression(calculationProperties.getFormula()).getValue(context, Double.class);
            Integer roundedOfferSalary = (int) (Math.round(offerSalary / 10000.0) * 10000);
            return roundedOfferSalary;
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    private void addCachedCalculationsContext(StandardEvaluationContext context){
        ExpressionParser parser = new SpelExpressionParser();
        for (CalculationProperties.Cached cached : calculationProperties.getCachedCalculations()){
            String name = cached.getName();
            String key = parser.parseExpression(cached.getKey()).getValue(context, String.class);
            String calculationString = cached.getCalculation();

            Double value = redisCache.calculate(name, key, context, calculationString);
            context.setVariable(name, value);
        }
    }

}
