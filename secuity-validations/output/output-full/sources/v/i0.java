package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i0 extends o1 {

    /* renamed from: b, reason: collision with root package name */
    public final k2 f3229b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(o3.a aVar) {
        super(aVar);
        u0 u0Var = u0.f3368i;
        this.f3229b = u0Var;
    }

    @Override // v.o1
    public final p1 a(Object obj) {
        return new p1(this, obj, obj == null, this.f3229b, true);
    }
}
