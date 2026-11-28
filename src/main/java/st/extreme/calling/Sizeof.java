package st.extreme.calling;

import com.carrotsearch.sizeof.RamUsageEstimator;

public class Sizeof {

    public long getsizeof(Object obj) {
        return RamUsageEstimator.shallowSizeOf(obj);
    }

}
