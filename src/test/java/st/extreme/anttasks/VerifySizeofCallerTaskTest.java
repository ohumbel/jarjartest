package st.extreme.anttasks;

import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Project;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VerifySizeofCallerTaskTest {

    @Test
    void testRepackagedResultJarStaticallyReferencesRepackagedSizeof() {
        File resultJar = new File("deployment/result.jar");
        assertThat(resultJar).exists();

        Set<String> referencedClasses = VerifySizeofCallerTask.extractReferencedClasses(
                resultJar,
                "st/extreme/calling/Sizeof.class"
        );

        assertThat(referencedClasses)
                .contains("st.extreme.sizeof.RamUsageEstimator")
                .doesNotContain("com.carrotsearch.sizeof.RamUsageEstimator");

        VerifySizeofCallerTask task = new VerifySizeofCallerTask();
        task.setProject(new Project());
        task.setJar(resultJar);
        task.setClassName("st.extreme.calling.Sizeof");
        task.setExpectedPackage("st.extreme.sizeof");
        task.setForbiddenPackage("com.carrotsearch.sizeof");

        task.execute();
    }

    @Test
    void testUnrepackagedJarFailsVerificationDueToForbiddenPackage() {
        File stextremeJar = new File("deployment/stextreme.jar");
        assertThat(stextremeJar).exists();

        VerifySizeofCallerTask task = new VerifySizeofCallerTask();
        task.setProject(new Project());
        task.setJar(stextremeJar);
        task.setClassName("st.extreme.calling.Sizeof");
        task.setExpectedPackage("st.extreme.sizeof");
        task.setForbiddenPackage("com.carrotsearch.sizeof");

        assertThatThrownBy(task::execute)
                .isInstanceOf(BuildException.class)
                .hasMessageContaining("forbidden package 'com.carrotsearch.sizeof'");
    }

    @Test
    void testMissingClassFailsVerification() {
        File resultJar = new File("deployment/result.jar");
        assertThat(resultJar).exists();

        VerifySizeofCallerTask task = new VerifySizeofCallerTask();
        task.setProject(new Project());
        task.setJar(resultJar);
        task.setClassName("st.extreme.calling.NonExistent");

        assertThatThrownBy(task::execute)
                .isInstanceOf(BuildException.class)
                .hasMessageContaining("not found");
    }
}
