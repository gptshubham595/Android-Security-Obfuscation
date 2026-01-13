package p1;

import d3.n;
import p3.h;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends h implements o3.c {

    /* renamed from: f, reason: collision with root package name */
    public static final d f2508f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f2509g;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2510e;

    static {
        int i4 = 1;
        f2508f = new d(i4, 0);
        f2509g = new d(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i4, int i5) {
        super(i4);
        this.f2510e = i5;
    }

    @Override // o3.c
    public final /* synthetic */ Object h(Object obj) {
        switch (this.f2510e) {
            case 0:
                return n.f1059a;
            default:
                throw null;
        }
    }
}
