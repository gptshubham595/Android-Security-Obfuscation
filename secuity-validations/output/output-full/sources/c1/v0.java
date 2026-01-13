package c1;

import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v0 implements Choreographer.FrameCallback, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f864d;

    public v0(w0 w0Var) {
        this.f864d = w0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        this.f864d.f919g.removeCallbacks(this);
        w0.m(this.f864d);
        w0 w0Var = this.f864d;
        synchronized (w0Var.f920h) {
            if (w0Var.f925m) {
                w0Var.f925m = false;
                ArrayList arrayList = w0Var.f922j;
                w0Var.f922j = w0Var.f923k;
                w0Var.f923k = arrayList;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((Choreographer.FrameCallback) arrayList.get(i4)).doFrame(j4);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0.m(this.f864d);
        w0 w0Var = this.f864d;
        synchronized (w0Var.f920h) {
            if (w0Var.f922j.isEmpty()) {
                w0Var.f918f.removeFrameCallback(this);
                w0Var.f925m = false;
            }
        }
    }
}
