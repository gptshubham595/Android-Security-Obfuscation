package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f331e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f332f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i4) {
        super(0);
        this.f331e = i4;
        this.f332f = eVar;
    }

    @Override // o3.a
    public final Object a() {
        switch (this.f331e) {
            case 0:
                this.f332f.b0();
                break;
            default:
                e eVar = this.f332f;
                h0.k kVar = eVar.f340r;
                p3.g.c(kVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                m.g gVar = (m.g) kVar;
                m.s sVar = (m.s) eVar.z(m.w.f2130a);
                if (!p3.g.a(sVar, gVar.f2083b)) {
                    gVar.f2083b = sVar;
                    gVar.f2082a.h(sVar);
                }
                break;
        }
        return d3.n.f1059a;
    }
}
