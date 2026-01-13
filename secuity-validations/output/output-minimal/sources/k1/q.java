package k1;

import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static AtomicInteger f3141a = new AtomicInteger(0);

    public static final int a() {
        return f3141a.addAndGet(1);
    }

    public static final i0.k b(i0.k kVar, boolean z4, u3.l lVar) {
        return kVar.e(new AppendedSemanticsElement(z4, lVar));
    }
}
