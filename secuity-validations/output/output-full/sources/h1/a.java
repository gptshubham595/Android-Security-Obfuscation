package h1;

import o3.c;
import p3.h;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends h implements c {

    /* renamed from: f, reason: collision with root package name */
    public static final a f1368f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f1369g;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1370e;

    static {
        int i4 = 1;
        f1368f = new a(i4, 0);
        f1369g = new a(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, int i5) {
        super(i4);
        this.f1370e = i5;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f1370e) {
            case 0:
                throw null;
            default:
                b1.c.i(obj);
                throw null;
        }
    }
}
