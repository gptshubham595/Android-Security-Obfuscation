package i0;

import i0.k;
import u3.q;
import v3.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f2743n = new a();

        a() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(k.b bVar) {
            return Boolean.valueOf(!(bVar instanceof h));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v.l f2744n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v.l lVar) {
            super(2);
            this.f2744n = lVar;
        }

        @Override // u3.p
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final k f(k kVar, k.b bVar) {
            boolean z4 = bVar instanceof h;
            k kVarC = bVar;
            if (z4) {
                q qVarF = ((h) bVar).f();
                v3.n.c(qVarF, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                kVarC = i.c(this.f2744n, (k) ((q) d0.c(qVarF, 3)).e(k.f2749a, this.f2744n, 0));
            }
            return kVar.e(kVarC);
        }
    }

    public static final k b(k kVar, u3.l lVar, q qVar) {
        return kVar.e(new h(lVar, qVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k c(v.l lVar, k kVar) {
        if (kVar.a(a.f2743n)) {
            return kVar;
        }
        lVar.g(1219399079);
        k kVar2 = (k) kVar.b(k.f2749a, new b(lVar));
        lVar.G();
        return kVar2;
    }

    public static final k d(v.l lVar, k kVar) {
        lVar.M(439770924);
        k kVarC = c(lVar, kVar);
        lVar.z();
        return kVarC;
    }
}
