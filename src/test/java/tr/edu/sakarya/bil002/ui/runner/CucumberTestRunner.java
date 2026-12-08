package tr.edu.sakarya.bil002.ui.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Cucumber senaryolarını JUnit 5 üzerinden çalıştıran koşucu sınıf (mvn test bunu çalıştırır).
 *
 * - @Suite + @IncludeEngines("cucumber"): JUnit Platform'a "bu paketi Cucumber motoruyla çalıştır" der.
 * - @SelectClasspathResource("features"): src/test/resources/features altındaki tüm .feature dosyalarını bulur.
 * - GLUE: adım tanımlarının (stepdefs) ve kancaların (hooks) bulunduğu paket.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "tr.edu.sakarya.bil002.ui")
public class CucumberTestRunner {
}
