package com.ofrsystem.calculation.config;

import com.ofrsystem.calculation.model.Skill;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@Setter
@Getter
@ConfigurationProperties(prefix = "calculation")
public class CalculationProperties {

    private String formula;

    private Coefficients coefficients;

    private List<Cached> cachedCalculations;

    @Setter
    @Getter
    public static class Coefficients {
        private Map<Skill, Double> coefficientGradeBase;
        private Double coefficientYearExperience;
        private Double coefficientCurrentSalary;
    }

    @Setter
    @Getter
    public static class Cached {
        private String name;
        private String key;
        private String calculation;
    }

}
