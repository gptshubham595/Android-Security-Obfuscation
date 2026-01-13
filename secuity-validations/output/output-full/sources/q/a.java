package q;

import p3.h;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends h implements o3.a {

    /* renamed from: f, reason: collision with root package name */
    public static final a f2532f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f2533g;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2534e;

    static {
        int i4 = 0;
        f2532f = new a(i4, 0);
        f2533g = new a(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, int i5) {
        super(i4);
        this.f2534e = i5;
    }

    @Override // o3.a
    public final Object a() {
        switch (this.f2534e) {
            case 0:
                return null;
            default:
                return d.f2539b;
        }
    }
}
