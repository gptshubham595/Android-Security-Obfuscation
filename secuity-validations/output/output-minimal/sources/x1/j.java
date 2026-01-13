package x1;

import java.util.ArrayList;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6057b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final j f6058c = new j(0);

    /* renamed from: d, reason: collision with root package name */
    private static final j f6059d = new j(1);

    /* renamed from: e, reason: collision with root package name */
    private static final j f6060e = new j(2);

    /* renamed from: a, reason: collision with root package name */
    private final int f6061a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final j a() {
            return j.f6060e;
        }

        public final j b() {
            return j.f6058c;
        }

        public final j c() {
            return j.f6059d;
        }

        private a() {
        }
    }

    public j(int i5) {
        this.f6061a = i5;
    }

    public final boolean d(j jVar) {
        int i5 = this.f6061a;
        return (jVar.f6061a | i5) == i5;
    }

    public final int e() {
        return this.f6061a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f6061a == ((j) obj).f6061a;
    }

    public int hashCode() {
        return this.f6061a;
    }

    public String toString() {
        if (this.f6061a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.f6061a & f6059d.f6061a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.f6061a & f6060e.f6061a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + a2.a.d(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
