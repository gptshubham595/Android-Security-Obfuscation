package m2;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2193d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2194e;

    public h(List list, int i4, Throwable th) {
        a.a.j(list, "initCallbacks cannot be null");
        this.f2193d = new ArrayList(list);
        this.f2194e = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f2193d;
        int size = arrayList.size();
        int i4 = 0;
        if (this.f2194e != 1) {
            while (i4 < size) {
                ((s1.g) arrayList.get(i4)).f2862b.f37e = s1.j.f2865a;
                i4++;
            }
            return;
        }
        while (i4 < size) {
            s1.g gVar = (s1.g) arrayList.get(i4);
            gVar.f2861a.setValue(Boolean.TRUE);
            gVar.f2862b.f37e = new s1.k(true);
            i4++;
        }
    }
}
