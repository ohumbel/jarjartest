package st.extreme.anttasks;

import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Project;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VerifyAsmCallerTaskTest {

    @Test
    void testRepackagedResultJarStaticallyReferencesRepackagedAsm() {
        File resultJar = new File("deployment/result.jar");
        assertThat(resultJar).exists();

        Set<String> referencedClasses = VerifyAsmCallerTask.extractReferencedClasses(
                resultJar,
                "st/extreme/calling/Asm.class"
        );

        assertThat(referencedClasses)
                .contains(
                        "st.extreme.objectweb.asm.ClassWriter",
                        "st.extreme.objectweb.asm.MethodVisitor",
                        "st.extreme.objectweb.asm.commons.Method",
                        "st.extreme.objectweb.asm.util.Textifier",
                        "st.extreme.objectweb.asm.util.TraceMethodVisitor"
                )
                .doesNotContain(
                        "org.objectweb.asm.ClassWriter",
                        "org.objectweb.asm.MethodVisitor",
                        "org.objectweb.asm.commons.Method",
                        "org.objectweb.asm.util.Textifier",
                        "org.objectweb.asm.util.TraceMethodVisitor"
                );

        VerifyAsmCallerTask task = new VerifyAsmCallerTask();
        task.setProject(new Project());
        task.setJar(resultJar);
        task.setClassName("st.extreme.calling.Asm");
        task.setExpectedPackage("st.extreme.objectweb.asm");
        task.setForbiddenPackage("org.objectweb.asm");

        task.execute();
    }

    @Test
    void testUnrepackagedJarFailsVerificationDueToForbiddenPackage() {
        File stextremeJar = new File("deployment/stextreme.jar");
        assertThat(stextremeJar).exists();

        VerifyAsmCallerTask task = new VerifyAsmCallerTask();
        task.setProject(new Project());
        task.setJar(stextremeJar);
        task.setClassName("st.extreme.calling.Asm");
        task.setExpectedPackage("st.extreme.objectweb.asm");
        task.setForbiddenPackage("org.objectweb.asm");

        assertThatThrownBy(task::execute)
                .isInstanceOf(BuildException.class)
                .hasMessageContaining("forbidden package 'org.objectweb.asm'");
    }

    @Test
    void testMissingClassFailsVerification() {
        File resultJar = new File("deployment/result.jar");
        assertThat(resultJar).exists();

        VerifyAsmCallerTask task = new VerifyAsmCallerTask();
        task.setProject(new Project());
        task.setJar(resultJar);
        task.setClassName("st.extreme.calling.NonExistent");

        assertThatThrownBy(task::execute)
                .isInstanceOf(BuildException.class)
                .hasMessageContaining("not found");
    }
}
