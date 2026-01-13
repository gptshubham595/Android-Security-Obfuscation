package f0;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final c1.s f1240a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1242c;

    /* renamed from: h, reason: collision with root package name */
    public b.t f1247h;

    /* renamed from: i, reason: collision with root package name */
    public y f1248i;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f1241b = new AtomicReference(null);

    /* renamed from: d, reason: collision with root package name */
    public final a4.v f1243d = new a4.v(1, this);

    /* renamed from: e, reason: collision with root package name */
    public final o f1244e = new o(1, this);

    /* renamed from: f, reason: collision with root package name */
    public final x.e f1245f = new x.e(new y[16]);

    /* renamed from: g, reason: collision with root package name */
    public final Object f1246g = new Object();

    /* renamed from: j, reason: collision with root package name */
    public long f1249j = -1;

    public z(c1.s sVar) {
        this.f1240a = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        boolean z4;
        Set set;
        Set set2;
        synchronized (this.f1246g) {
            z4 = this.f1242c;
        }
        if (z4) {
            return false;
        }
        boolean z5 = false;
        while (true) {
            AtomicReference atomicReference = this.f1241b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                List list = null;
                List listSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        v.s.d("Unexpected notification");
                        throw new d3.d();
                    }
                    List list2 = (List) obj;
                    Set set3 = (Set) list2.get(0);
                    if (list2.size() == 2) {
                        listSubList = list2.get(1);
                    } else if (list2.size() > 2) {
                        listSubList = list2.subList(1, list2.size());
                    }
                    set2 = set3;
                    list = listSubList;
                }
                while (!atomicReference.compareAndSet(obj, list)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z5;
            }
            synchronized (this.f1246g) {
                x.e eVar = this.f1245f;
                Object[] objArr = eVar.f3741d;
                int i4 = eVar.f3743f;
                for (int i5 = 0; i5 < i4; i5++) {
                    z5 = ((y) objArr[i5]).b(set) || z5;
                }
            }
        }
    }
}
