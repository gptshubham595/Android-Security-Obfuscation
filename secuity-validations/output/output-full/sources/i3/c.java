package i3;

import h3.i;
import p3.g;
import p3.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends j3.c {

    /* renamed from: g, reason: collision with root package name */
    public int f1758g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o3.e f1759h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h3.d f1760i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h3.d dVar, i iVar, o3.e eVar, h3.d dVar2) {
        super(dVar, iVar);
        this.f1759h = eVar;
        this.f1760i = dVar2;
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        int i4 = this.f1758g;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f1758g = 2;
            r3.a.M(obj);
            return obj;
        }
        this.f1758g = 1;
        r3.a.M(obj);
        o3.e eVar = this.f1759h;
        g.c(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        q.b(2, eVar);
        return eVar.g(this.f1760i, this);
    }
}
