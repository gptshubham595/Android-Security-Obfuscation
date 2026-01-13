package b4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w3.d1;
import w3.h0;
import w3.z;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends z implements j3.d, h3.d {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f601k = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: g, reason: collision with root package name */
    public final w3.p f602g;

    /* renamed from: h, reason: collision with root package name */
    public final j3.c f603h;

    /* renamed from: i, reason: collision with root package name */
    public Object f604i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f605j;

    public f(w3.p pVar, j3.c cVar) {
        super(-1);
        this.f602g = pVar;
        this.f603h = cVar;
        this.f604i = a.f590b;
        this.f605j = a.k(cVar.j());
    }

    @Override // j3.d
    public final j3.d e() {
        return this.f603h;
    }

    @Override // w3.z
    public final Object h() {
        Object obj = this.f604i;
        this.f604i = a.f590b;
        return obj;
    }

    @Override // h3.d
    public final h3.i j() {
        return this.f603h.j();
    }

    @Override // h3.d
    public final void n(Object obj) {
        Throwable thA = d3.k.a(obj);
        Object mVar = thA == null ? obj : new w3.m(thA, false);
        j3.c cVar = this.f603h;
        h3.i iVarJ = cVar.j();
        w3.p pVar = this.f602g;
        if (pVar.j(iVarJ)) {
            this.f604i = mVar;
            this.f3733f = 0;
            pVar.i(cVar.j(), this);
            return;
        }
        h0 h0VarA = d1.a();
        if (h0VarA.f3675f >= 4294967296L) {
            this.f604i = mVar;
            this.f3733f = 0;
            h0VarA.n(this);
            return;
        }
        h0VarA.v(true);
        try {
            h3.i iVarJ2 = cVar.j();
            Object objL = a.l(iVarJ2, this.f605j);
            try {
                cVar.n(obj);
                while (h0VarA.x()) {
                }
            } finally {
                a.g(iVarJ2, objL);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f602g + ", " + w3.u.l(this.f603h) + ']';
    }

    @Override // w3.z
    public final h3.d c() {
        return this;
    }
}
