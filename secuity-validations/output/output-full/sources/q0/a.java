package q0;

import d3.n;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends p3.h implements o3.c {

    /* renamed from: f, reason: collision with root package name */
    public static final a f2540f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f2541g;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2542e;

    static {
        int i4 = 1;
        f2540f = new a(i4, 0);
        f2541g = new a(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, int i5) {
        super(i4);
        this.f2542e = i5;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f2542e) {
            case 0:
                break;
            default:
                p0.d.H((p0.d) obj, n0.l.f2269e, 0L, 126);
                break;
        }
        return n.f1059a;
    }
}
