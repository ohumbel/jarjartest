package st.extreme.anttasks;

public class VerifyXercesCallerTask extends VerifyCallerTask {

    public VerifyXercesCallerTask() {
        setClassName("st.extreme.calling.Xerces");
        setExpectedPackage("st.extreme.apache");
        setForbiddenPackage("org.apache");
    }
}
