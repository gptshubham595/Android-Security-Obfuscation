package v1;

import android.text.style.TtsSpan;
import i3.l;
import n1.q2;
import n1.s2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {
    public static final TtsSpan a(q2 q2Var) {
        if (q2Var instanceof s2) {
            return b((s2) q2Var);
        }
        throw new l();
    }

    public static final TtsSpan b(s2 s2Var) {
        return new TtsSpan.VerbatimBuilder(s2Var.a()).build();
    }
}
