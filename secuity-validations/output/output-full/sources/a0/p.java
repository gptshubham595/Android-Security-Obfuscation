package a0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f33g;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f33g) {
            case 0:
                int i4 = this.f32f;
                this.f32f = i4 + 2;
                Object[] objArr = this.f30d;
                return new a(0, objArr[i4], objArr[i4 + 1]);
            case 1:
                int i5 = this.f32f;
                this.f32f = i5 + 2;
                return this.f30d[i5];
            default:
                int i6 = this.f32f;
                this.f32f = i6 + 2;
                return this.f30d[i6 + 1];
        }
    }
}
