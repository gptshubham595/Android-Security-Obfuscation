package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1227b;

    public /* synthetic */ x(int i4, Object obj) {
        this.f1226a = i4;
        this.f1227b = obj;
    }

    public final void a() {
        switch (this.f1226a) {
            case 0:
                y yVar = (y) this.f1227b;
                yVar.f1237j--;
                break;
            default:
                v.q qVar = (v.q) this.f1227b;
                qVar.A--;
                break;
        }
    }

    public final void b() {
        switch (this.f1226a) {
            case 0:
                ((y) this.f1227b).f1237j++;
                break;
            default:
                ((v.q) this.f1227b).A++;
                break;
        }
    }
}
