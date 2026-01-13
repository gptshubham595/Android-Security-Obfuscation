package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d0 implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public final d0.a f1157d = new d0.a(0);

    public final boolean e(int i4) {
        return (i4 & this.f1157d.get()) != 0;
    }

    public final void f(int i4) {
        d0.a aVar;
        int i5;
        do {
            aVar = this.f1157d;
            i5 = aVar.get();
            if ((i5 & i4) != 0) {
                return;
            }
        } while (!aVar.compareAndSet(i5, i5 | i4));
    }
}
