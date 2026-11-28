package st.extreme.anttasks;

public class VerifySizeofCallerTask extends VerifyCallerTask {

    public VerifySizeofCallerTask() {
        setClassName("st.extreme.calling.Sizeof");
        setExpectedPackage("st.extreme.sizeof");
        setForbiddenPackage("com.carrotsearch.sizeof");
    }
}
