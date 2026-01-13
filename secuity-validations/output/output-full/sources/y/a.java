package y;

import e3.e;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: d, reason: collision with root package name */
    public final z.b f3765d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3766e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3767f;

    public a(z.b bVar, int i4, int i5) {
        this.f3765d = bVar;
        this.f3766e = i4;
        a.a.l(i4, i5, bVar.a());
        this.f3767f = i5 - i4;
    }

    @Override // e3.a
    public final int a() {
        return this.f3767f;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.a.i(i4, this.f3767f);
        return this.f3765d.get(this.f3766e + i4);
    }

    @Override // e3.e, java.util.List
    public final List subList(int i4, int i5) {
        a.a.l(i4, i5, this.f3767f);
        int i6 = this.f3766e;
        return new a(this.f3765d, i4 + i6, i6 + i5);
    }
}
