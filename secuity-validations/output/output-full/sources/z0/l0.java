package z0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public v f3890a;

    /* renamed from: b, reason: collision with root package name */
    public final k0 f3891b = new k0(this, 2);

    /* renamed from: c, reason: collision with root package name */
    public final k0 f3892c = new k0(this, 0);

    /* renamed from: d, reason: collision with root package name */
    public final k0 f3893d = new k0(this, 1);

    public final v a() {
        v vVar = this.f3890a;
        if (vVar != null) {
            return vVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
