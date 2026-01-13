package g4;

import v3.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final u3.q f2359a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.l implements u3.q {

        /* renamed from: v, reason: collision with root package name */
        public static final a f2360v = new a();

        a() {
            super(3, f4.d.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // u3.q
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object e(f4.d dVar, Object obj, m3.d dVar2) {
            return dVar.l(obj, dVar2);
        }
    }

    static {
        a aVar = a.f2360v;
        v3.n.c(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f2359a = (u3.q) d0.c(aVar, 3);
    }
}
