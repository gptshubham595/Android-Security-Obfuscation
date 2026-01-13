package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3658a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3659b;

    public /* synthetic */ e(int i4, Object obj) {
        this.f3658a = i4;
        this.f3659b = obj;
    }

    public final String toString() {
        switch (this.f3658a) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((o3.c) this.f3659b).getClass().getSimpleName() + '@' + u.e(this) + ']';
            default:
                return "DisposeOnCancel[" + ((b0) this.f3659b) + ']';
        }
    }
}
