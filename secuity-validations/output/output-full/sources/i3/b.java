package i3;

import j3.g;
import p3.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: e, reason: collision with root package name */
    public int f1755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3.e f1756f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h3.d f1757g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h3.d dVar, h3.d dVar2, o3.e eVar) {
        super(dVar);
        this.f1756f = eVar;
        this.f1757g = dVar2;
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        int i4 = this.f1755e;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f1755e = 2;
            r3.a.M(obj);
            return obj;
        }
        this.f1755e = 1;
        r3.a.M(obj);
        o3.e eVar = this.f1756f;
        p3.g.c(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        q.b(2, eVar);
        return eVar.g(this.f1757g, this);
    }
}
