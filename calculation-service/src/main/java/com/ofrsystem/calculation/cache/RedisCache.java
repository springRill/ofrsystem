package com.ofrsystem.calculation.cache;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

@Service
public class RedisCache {

    @Cacheable(value = "calculatedCache", key = "#name + '_' + #key")
    public Double calculate(String name, String key, StandardEvaluationContext context, String calculationString){
        ExpressionParser parser = new SpelExpressionParser();
        Double value = parser.parseExpression(calculationString).getValue(context, Double.class);
        return value;
    }

/*
    @CachePut(value = "skillFactor", key = "#candidate.skill")
    public Double updateSkillYearsFactor(Candidate candidate) {
        return switch (candidate.skill()){
            case JUNIOR -> 1.0;
            case MIDDLE -> 2.0;
            case SENIOR -> 3.0;
        };
    }

    @CacheEvict(value = "skillFactor", key = "#candidate.skill")
    public void deleteSkillYearsFactor(Candidate candidate) {
    }
*/
}
