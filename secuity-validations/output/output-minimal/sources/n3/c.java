package n3;

import i3.q;
import m3.g;
import o3.h;
import o3.j;
import u3.p;
import v3.d0;
import v3.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends j {

        /* renamed from: n, reason: collision with root package name */
        private int f3791n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ p f3792o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f3793p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m3.d dVar, p pVar, Object obj) {
            super(dVar);
            this.f3792o = pVar;
            this.f3793p = obj;
            n.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // o3.a
        protected Object r(Object obj) {
            int i5 = this.f3791n;
            if (i5 == 0) {
                this.f3791n = 1;
                q.b(obj);
                n.c(this.f3792o, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) d0.c(this.f3792o, 2)).f(this.f3793p, this);
            }
            if (i5 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f3791n = 2;
            q.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        private int f3794p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ p f3795q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ Object f3796r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(m3.d dVar, g gVar, p pVar, Object obj) {
            super(dVar, gVar);
            this.f3795q = pVar;
            this.f3796r = obj;
            n.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // o3.a
        protected Object r(Object obj) {
            int i5 = this.f3794p;
            if (i5 == 0) {
                this.f3794p = 1;
                q.b(obj);
                n.c(this.f3795q, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) d0.c(this.f3795q, 2)).f(this.f3796r, this);
            }
            if (i5 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f3794p = 2;
            q.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: n3.c$c, reason: collision with other inner class name */
    public static final class C0073c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0073c(m3.d dVar) {
            super(dVar);
            n.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // o3.a
        protected Object r(Object obj) {
            q.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d extends o3.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(m3.d dVar, g gVar) {
            super(dVar, gVar);
            n.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // o3.a
        protected Object r(Object obj) {
            q.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static m3.d a(p pVar, Object obj, m3.d dVar) {
        n.e(pVar, "<this>");
        n.e(dVar, "completion");
        m3.d dVarA = h.a(dVar);
        if (pVar instanceof o3.a) {
            return ((o3.a) pVar).o(obj, dVarA);
        }
        g gVarD = dVarA.d();
        return gVarD == m3.h.f3540m ? new a(dVarA, pVar, obj) : new b(dVarA, gVarD, pVar, obj);
    }

    private static final m3.d b(m3.d dVar) {
        g gVarD = dVar.d();
        return gVarD == m3.h.f3540m ? new C0073c(dVar) : new d(dVar, gVarD);
    }

    public static m3.d c(m3.d dVar) {
        m3.d dVarT;
        n.e(dVar, "<this>");
        o3.d dVar2 = dVar instanceof o3.d ? (o3.d) dVar : null;
        return (dVar2 == null || (dVarT = dVar2.t()) == null) ? dVar : dVarT;
    }

    public static Object d(p pVar, Object obj, m3.d dVar) {
        n.e(pVar, "<this>");
        n.e(dVar, "completion");
        return ((p) d0.c(pVar, 2)).f(obj, b(h.a(dVar)));
    }
}
