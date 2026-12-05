package st.extreme.anttasks;

import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Project;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VerifyXercesCallerTaskTest {

    @Test
    void testRepackagedResultJarStaticallyReferencesRepackagedXerces() {
        File resultJar = new File("deployment/result.jar");
        assertThat(resultJar).exists();

        Set<String> referencedClasses = VerifyXercesCallerTask.extractReferencedClasses(
                resultJar,
                "st/extreme/calling/Xerces.class"
        );

        assertThat(referencedClasses)
                .contains(
                        "st.extreme.apache.xerces.parsers.SAXParser",
                        "st.extreme.apache.xml.serialize.HTMLSerializer"
                )
                .doesNotContain(
                        "org.apache.xerces.parsers.SAXParser",
                        "org.apache.xml.serialize.HTMLSerializer"
                );

        VerifyXercesCallerTask task = new VerifyXercesCallerTask();
        task.setProject(new Project());
        task.setJar(resultJar);
        task.setClassName("st.extreme.calling.Xerces");
        task.setExpectedPackage("st.extreme.apache");
        task.setForbiddenPackage("org.apache");

        task.execute();
    }

    @Test
    void testUnrepackagedJarFailsVerificationDueToForbiddenPackage() {
        File stextremeJar = new File("deployment/stextreme.jar");
        assertThat(stextremeJar).exists();

        VerifyXercesCallerTask task = new VerifyXercesCallerTask();
        task.setProject(new Project());
        task.setJar(stextremeJar);
        task.setClassName("st.extreme.calling.Xerces");
        task.setExpectedPackage("st.extreme.apache");
        task.setForbiddenPackage("org.apache");

        assertThatThrownBy(task::execute)
                .isInstanceOf(BuildException.class)
                .hasMessageContaining("forbidden package 'org.apache'");
    }

    @Test
    void testMissingClassFailsVerification() {
        File resultJar = new File("deployment/result.jar");
        assertThat(resultJar).exists();

        VerifyXercesCallerTask task = new VerifyXercesCallerTask();
        task.setProject(new Project());
        task.setJar(resultJar);
        task.setClassName("st.extreme.calling.NonExistent");

        assertThatThrownBy(task::execute)
                .isInstanceOf(BuildException.class)
                .hasMessageContaining("not found");
    }
}
