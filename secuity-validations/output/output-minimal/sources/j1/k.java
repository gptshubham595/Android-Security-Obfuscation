package j1;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import c4.h0;
import i3.x;
import j1.c;
import java.util.function.Consumer;
import k1.u;
import p0.q1;
import v.n4;
import v.v1;
import v3.o;
import y1.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k implements c.a {

    /* renamed from: a, reason: collision with root package name */
    private final v1 f2933a = n4.c(Boolean.FALSE, null, 2, null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.a implements u3.l {
        a(Object obj) {
            super(1, obj, x.c.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void c(l lVar) {
            ((x.c) this.f5590m).b(lVar);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l) obj);
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final b f2934n = new b();

        b() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Comparable i(l lVar) {
            return Integer.valueOf(lVar.b());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final c f2935n = new c();

        c() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Comparable i(l lVar) {
            return Integer.valueOf(lVar.d().e());
        }
    }

    private final void e(boolean z4) {
        this.f2933a.setValue(Boolean.valueOf(z4));
    }

    @Override // j1.c.a
    public void a() {
        e(true);
    }

    @Override // j1.c.a
    public void b() {
        e(false);
    }

    public final boolean c() {
        return ((Boolean) this.f2933a.getValue()).booleanValue();
    }

    public final void d(View view, u uVar, m3.g gVar, Consumer consumer) {
        x.c cVar = new x.c(new l[16], 0);
        m.e(uVar.d(), 0, new a(cVar), 2, null);
        cVar.v(l3.a.b(b.f2934n, c.f2935n));
        l lVar = (l) (cVar.k() != 0 ? cVar.f5856m[cVar.k() - 1] : null);
        if (lVar == null) {
            return;
        }
        j1.c cVar2 = new j1.c(lVar.c(), lVar.d(), h0.a(gVar), this, view);
        o0.g gVarB = b1.j.b(lVar.a());
        long jI = lVar.d().i();
        ScrollCaptureTarget scrollCaptureTargetA = h.a(view, q1.b(p.a(gVarB)), new Point(y1.m.g(jI), y1.m.h(jI)), i.a(cVar2));
        scrollCaptureTargetA.setScrollBounds(q1.b(lVar.d()));
        consumer.accept(scrollCaptureTargetA);
    }
}
