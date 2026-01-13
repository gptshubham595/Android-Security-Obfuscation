package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public h0.l f348a;

    /* renamed from: b, reason: collision with root package name */
    public int f349b;

    /* renamed from: c, reason: collision with root package name */
    public x.e f350c;

    /* renamed from: d, reason: collision with root package name */
    public x.e f351d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f352e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f353f;

    public e1(g1 g1Var, h0.l lVar, int i4, x.e eVar, x.e eVar2, boolean z4) {
        this.f353f = g1Var;
        this.f348a = lVar;
        this.f349b = i4;
        this.f350c = eVar;
        this.f351d = eVar2;
        this.f352e = z4;
    }

    public final boolean a(int i4, int i5) {
        x.e eVar = this.f350c;
        int i6 = this.f349b;
        h0.k kVar = (h0.k) eVar.f3741d[i4 + i6];
        h0.k kVar2 = (h0.k) this.f351d.f3741d[i6 + i5];
        return p3.g.a(kVar, kVar2) || kVar.getClass() == kVar2.getClass();
    }
}
