package c1;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w0 extends w3.p {

    /* renamed from: p, reason: collision with root package name */
    public static final d3.l f916p = a.a.x(l0.f737k);

    /* renamed from: q, reason: collision with root package name */
    public static final u0 f917q = new u0(0);

    /* renamed from: f, reason: collision with root package name */
    public final Choreographer f918f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f919g;

    /* renamed from: l, reason: collision with root package name */
    public boolean f924l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f925m;

    /* renamed from: o, reason: collision with root package name */
    public final y0 f927o;

    /* renamed from: h, reason: collision with root package name */
    public final Object f920h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public final e3.k f921i = new e3.k();

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f922j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f923k = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final v0 f926n = new v0(this);

    public w0(Choreographer choreographer, Handler handler) {
        this.f918f = choreographer;
        this.f919g = handler;
        this.f927o = new y0(choreographer, this);
    }

    public static final void m(w0 w0Var) {
        Runnable runnable;
        boolean z4;
        do {
            synchronized (w0Var.f920h) {
                e3.k kVar = w0Var.f921i;
                runnable = (Runnable) (kVar.isEmpty() ? null : kVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (w0Var.f920h) {
                    e3.k kVar2 = w0Var.f921i;
                    runnable = (Runnable) (kVar2.isEmpty() ? null : kVar2.removeFirst());
                }
            }
            synchronized (w0Var.f920h) {
                if (w0Var.f921i.isEmpty()) {
                    z4 = false;
                    w0Var.f924l = false;
                } else {
                    z4 = true;
                }
            }
        } while (z4);
    }

    @Override // w3.p
    public final void i(h3.i iVar, Runnable runnable) {
        synchronized (this.f920h) {
            this.f921i.addLast(runnable);
            if (!this.f924l) {
                this.f924l = true;
                this.f919g.post(this.f926n);
                if (!this.f925m) {
                    this.f925m = true;
                    this.f918f.postFrameCallback(this.f926n);
                }
            }
        }
    }
}
