package m;

import androidx.compose.ui.layout.l;
import i0.d;
import i3.x;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final HashMap f3437a = c(true);

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap f3438b = c(false);

    /* renamed from: c, reason: collision with root package name */
    private static final b1.p f3439c = new d(i0.d.f2704a.m(), false);

    /* renamed from: d, reason: collision with root package name */
    private static final b1.p f3440d = a.f3441a;

    private static final HashMap c(boolean z4) {
        HashMap map = new HashMap(9);
        d.a aVar = i0.d.f2704a;
        d(map, z4, aVar.m());
        d(map, z4, aVar.k());
        d(map, z4, aVar.l());
        d(map, z4, aVar.g());
        d(map, z4, aVar.d());
        d(map, z4, aVar.e());
        d(map, z4, aVar.c());
        d(map, z4, aVar.a());
        d(map, z4, aVar.b());
        return map;
    }

    private static final void d(HashMap map, boolean z4, i0.d dVar) {
        map.put(dVar, new d(dVar, z4));
    }

    private static final b e(b1.o oVar) {
        oVar.K();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(b1.o oVar) {
        e(oVar);
        return false;
    }

    public static final b1.p g(i0.d dVar, boolean z4) {
        b1.p pVar = (b1.p) (z4 ? f3437a : f3438b).get(dVar);
        return pVar == null ? new d(dVar, z4) : pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(l.a aVar, androidx.compose.ui.layout.l lVar, b1.o oVar, y1.s sVar, int i5, int i6, i0.d dVar) {
        e(oVar);
        l.a.N(aVar, lVar, dVar.a(y1.r.a(lVar.C0(), lVar.s0()), y1.r.a(i5, i6), sVar), 0.0f, 2, null);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a implements b1.p {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3441a = new a();

        a() {
        }

        @Override // b1.p
        public final b1.q a(androidx.compose.ui.layout.i iVar, List list, long j5) {
            return androidx.compose.ui.layout.i.Z(iVar, y1.b.n(j5), y1.b.m(j5), null, C0065a.f3442n, 4, null);
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: m.c$a$a, reason: collision with other inner class name */
        static final class C0065a extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            public static final C0065a f3442n = new C0065a();

            C0065a() {
                super(1);
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((l.a) obj);
                return x.f2830a;
            }

            public final void c(l.a aVar) {
            }
        }
    }
}
