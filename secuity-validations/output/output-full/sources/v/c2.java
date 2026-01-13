package v;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c2 implements Iterable, q3.a {

    /* renamed from: e, reason: collision with root package name */
    public int f3160e;

    /* renamed from: g, reason: collision with root package name */
    public int f3162g;

    /* renamed from: h, reason: collision with root package name */
    public int f3163h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3165j;

    /* renamed from: k, reason: collision with root package name */
    public int f3166k;

    /* renamed from: m, reason: collision with root package name */
    public HashMap f3168m;

    /* renamed from: n, reason: collision with root package name */
    public i.v f3169n;

    /* renamed from: d, reason: collision with root package name */
    public int[] f3159d = new int[0];

    /* renamed from: f, reason: collision with root package name */
    public Object[] f3161f = new Object[0];

    /* renamed from: i, reason: collision with root package name */
    public final Object f3164i = new Object();

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f3167l = new ArrayList();

    public final int a(a aVar) {
        if (this.f3165j) {
            s.c("Use active SlotWriter to determine anchor location instead");
        }
        if (!aVar.a()) {
            n1.a("Anchor refers to a group that was removed");
        }
        return aVar.f3132a;
    }

    public final void b() {
        this.f3168m = new HashMap();
    }

    public final b2 c() {
        if (this.f3165j) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f3163h++;
        return new b2(this);
    }

    public final f2 d() {
        if (this.f3165j) {
            s.c("Cannot start a writer when another writer is pending");
        }
        if (this.f3163h > 0) {
            s.c("Cannot start a writer when a reader is pending");
        }
        this.f3165j = true;
        this.f3166k++;
        return new f2(this);
    }

    public final boolean e(a aVar) {
        int iE;
        return aVar.a() && (iE = e2.e(this.f3167l, aVar.f3132a, this.f3160e)) >= 0 && p3.g.a(this.f3167l.get(iE), aVar);
    }

    public final m0 f(int i4) {
        int i5;
        ArrayList arrayList;
        int iE;
        HashMap map = this.f3168m;
        if (map != null) {
            if (this.f3165j) {
                s.c("use active SlotWriter to crate an anchor for location instead");
            }
            a aVar = (i4 < 0 || i4 >= (i5 = this.f3160e) || (iE = e2.e((arrayList = this.f3167l), i4, i5)) < 0) ? null : (a) arrayList.get(iE);
            if (aVar != null) {
                return (m0) map.get(aVar);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new l0(this, 0, this.f3160e);
    }
}
