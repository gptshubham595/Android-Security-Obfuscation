package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t extends a4.d {

    /* renamed from: a, reason: collision with root package name */
    public long f4057a;

    /* renamed from: b, reason: collision with root package name */
    public w3.g f4058b;

    @Override // a4.d
    public final boolean a(a4.b bVar) {
        a4.y yVar = (a4.y) bVar;
        if (this.f4057a >= 0) {
            return false;
        }
        long j4 = yVar.f115l;
        if (j4 < yVar.f116m) {
            yVar.f116m = j4;
        }
        this.f4057a = j4;
        return true;
    }

    @Override // a4.d
    public final h3.d[] b(a4.b bVar) {
        long j4 = this.f4057a;
        this.f4057a = -1L;
        this.f4058b = null;
        return ((a4.y) bVar).w(j4);
    }
}
