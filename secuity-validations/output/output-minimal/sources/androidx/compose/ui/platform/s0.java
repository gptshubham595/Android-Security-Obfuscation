package androidx.compose.ui.platform;

import android.view.Choreographer;
import i3.p;
import m3.g;
import v.n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class s0 implements v.n1 {

    /* renamed from: m, reason: collision with root package name */
    private final Choreographer f834m;

    /* renamed from: n, reason: collision with root package name */
    private final q0 f835n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ q0 f836n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f837o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q0 q0Var, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f836n = q0Var;
            this.f837o = frameCallback;
        }

        public final void c(Throwable th) {
            this.f836n.Q(this.f837o);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Throwable) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f839o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f839o = frameCallback;
        }

        public final void c(Throwable th) {
            s0.this.d().removeFrameCallback(this.f839o);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Throwable) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c implements Choreographer.FrameCallback {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ c4.k f840m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ s0 f841n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.l f842o;

        c(c4.k kVar, s0 s0Var, u3.l lVar) {
            this.f840m = kVar;
            this.f841n = s0Var;
            this.f842o = lVar;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j5) {
            Object objA;
            c4.k kVar = this.f840m;
            u3.l lVar = this.f842o;
            try {
                p.a aVar = i3.p.f2818m;
                objA = i3.p.a(lVar.i(Long.valueOf(j5)));
            } catch (Throwable th) {
                p.a aVar2 = i3.p.f2818m;
                objA = i3.p.a(i3.q.a(th));
            }
            kVar.v(objA);
        }
    }

    public s0(Choreographer choreographer, q0 q0Var) {
        this.f834m = choreographer;
        this.f835n = q0Var;
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return n1.a.b(this, cVar);
    }

    public final Choreographer d() {
        return this.f834m;
    }

    @Override // m3.g
    public m3.g h(g.c cVar) {
        return n1.a.c(this, cVar);
    }

    @Override // m3.g
    public m3.g t(m3.g gVar) {
        return n1.a.d(this, gVar);
    }

    @Override // v.n1
    public Object y(u3.l lVar, m3.d dVar) {
        q0 q0Var = this.f835n;
        if (q0Var == null) {
            g.b bVarA = dVar.d().a(m3.e.f3537i);
            q0Var = bVarA instanceof q0 ? (q0) bVarA : null;
        }
        c4.l lVar2 = new c4.l(n3.b.c(dVar), 1);
        lVar2.B();
        c cVar = new c(lVar2, this, lVar);
        if (q0Var == null || !v3.n.a(q0Var.K(), d())) {
            d().postFrameCallback(cVar);
            lVar2.G(new b(cVar));
        } else {
            q0Var.P(cVar);
            lVar2.G(new a(q0Var, cVar));
        }
        Object objT = lVar2.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT;
    }

    @Override // m3.g
    public Object z(Object obj, u3.p pVar) {
        return n1.a.a(this, obj, pVar);
    }
}
