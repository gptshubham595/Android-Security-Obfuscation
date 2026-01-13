package m;

import androidx.compose.ui.platform.g2;
import androidx.compose.ui.platform.h2;
import i3.x;
import v.v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final c1.k f3521a = c1.e.a(a.f3522n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f3522n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final q a() {
            return s.a(0, 0, 0, 0);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u3.l f3523n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(u3.l lVar) {
            super(1);
            this.f3523n = lVar;
        }

        public final void c(h2 h2Var) {
            throw null;
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            e.b.a(obj);
            c(null);
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.q {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u3.l f3524n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(u3.l lVar) {
            super(3);
            this.f3524n = lVar;
        }

        public final i0.k c(i0.k kVar, v.l lVar, int i5) {
            lVar.M(-1608161351);
            if (v.L()) {
                v.U(-1608161351, i5, -1, "androidx.compose.foundation.layout.onConsumedWindowInsetsChanged.<anonymous> (WindowInsetsPadding.kt:125)");
            }
            boolean zL = lVar.L(this.f3524n);
            u3.l lVar2 = this.f3524n;
            Object objJ = lVar.j();
            if (zL || objJ == v.l.f5366a.a()) {
                objJ = new f(lVar2);
                lVar.A(objJ);
            }
            f fVar = (f) objJ;
            if (v.L()) {
                v.T();
            }
            lVar.z();
            return fVar;
        }

        @Override // u3.q
        public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
            return c((i0.k) obj, (v.l) obj2, ((Number) obj3).intValue());
        }
    }

    public static final c1.k a() {
        return f3521a;
    }

    public static final i0.k b(i0.k kVar, u3.l lVar) {
        return i0.i.b(kVar, g2.b() ? new b(lVar) : g2.a(), new c(lVar));
    }
}
