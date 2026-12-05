package st.extreme.calling;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.commons.Method;
import org.objectweb.asm.util.Textifier;
import org.objectweb.asm.util.TraceMethodVisitor;


public class Asm {
    private ClassWriter classWriter;
    private TraceMethodVisitor visitor;

    public void initialize(){
        this.classWriter = new ClassWriter(ClassWriter.COMPUTE_FRAMES) {
            @Override
            protected ClassLoader getClassLoader() {
                ClassLoader cl = Asm.class.getClassLoader();
                return cl != null ? cl : super.getClassLoader();
            }
        };
    }

    public Method getInitMethod() {
        return Method.getMethod("void <init>()");
    }


    public void setMethodVisitor(MethodVisitor mv) {
        Textifier textifier = new Textifier();
        this.visitor = new TraceMethodVisitor(mv, textifier);
    }
}
