package com.example.Vaccination;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class ApplicationContextTest {

    @Test
    void loadsUserVaccineCombinationsFromXmlConfiguration() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml")) {
            User fatherCovid = context.getBean("fatherCovid", User.class);
            User motherPolio = context.getBean("motherPolio", User.class);
            User selfTyphoid = context.getBean("selfTyphoid", User.class);
            User spouseCovid = context.getBean("spouseCovid", User.class);

            assertNotNull(fatherCovid);
            assertNotNull(motherPolio);
            assertNotNull(selfTyphoid);
            assertNotNull(spouseCovid);

            assertEquals("Covid", fatherCovid.getVaccineDetails().getType());
            assertEquals("Polio", motherPolio.getVaccineDetails().getType());
            assertEquals("Typhoid", selfTyphoid.getVaccineDetails().getType());
            assertEquals("Covid", spouseCovid.getVaccineDetails().getType());
        }
    }
}
