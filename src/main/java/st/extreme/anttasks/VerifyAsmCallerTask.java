package st.extreme.anttasks;

public class VerifyAsmCallerTask extends VerifyCallerTask {

    public VerifyAsmCallerTask() {
        setClassName("st.extreme.calling.Asm");
        setExpectedPackage("st.extreme.objectweb.asm");
        setForbiddenPackage("org.objectweb.asm");
    }
}
