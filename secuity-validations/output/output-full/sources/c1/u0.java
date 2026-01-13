package c1;

import android.os.Looper;
import android.view.Choreographer;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u0 extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f847a;

    public /* synthetic */ u0(int i4) {
        this.f847a = i4;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f847a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                w0 w0Var = new w0(choreographer, a.a.o(looperMyLooper));
                return r3.a.G(w0Var, w0Var.f927o);
            default:
                return new s1();
        }
    }
}
