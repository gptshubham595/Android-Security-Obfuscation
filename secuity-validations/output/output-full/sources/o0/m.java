package o0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f2390b;

    public /* synthetic */ m(q qVar, int i4) {
        this.f2389a = i4;
        this.f2390b = qVar;
    }

    @Override // o0.i
    public final double a(double d5) {
        switch (this.f2389a) {
            case 0:
                return o.d.i(this.f2390b.f2405k.a(d5), r10.f2399e, r10.f2400f);
            default:
                return this.f2390b.f2407m.a(o.d.i(d5, r0.f2399e, r0.f2400f));
        }
    }
}
