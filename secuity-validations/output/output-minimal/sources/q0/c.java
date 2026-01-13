package q0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f4161d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f4162a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4163b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4164c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c(String str, long j5, int i5, v3.h hVar) {
        this(str, j5, i5);
    }

    public final int a() {
        return b.f(this.f4163b);
    }

    public final int b() {
        return this.f4164c;
    }

    public abstract float c(int i5);

    public abstract float d(int i5);

    public final long e() {
        return this.f4163b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4164c == cVar.f4164c && v3.n.a(this.f4162a, cVar.f4162a)) {
            return b.e(this.f4163b, cVar.f4163b);
        }
        return false;
    }

    public final String f() {
        return this.f4162a;
    }

    public boolean g() {
        return false;
    }

    public abstract long h(float f5, float f6, float f7);

    public int hashCode() {
        return (((this.f4162a.hashCode() * 31) + b.g(this.f4163b)) * 31) + this.f4164c;
    }

    public abstract float i(float f5, float f6, float f7);

    public abstract long j(float f5, float f6, float f7, float f8, c cVar);

    public String toString() {
        return this.f4162a + " (id=" + this.f4164c + ", model=" + ((Object) b.h(this.f4163b)) + ')';
    }

    private c(String str, long j5, int i5) {
        this.f4162a = str;
        this.f4163b = j5;
        this.f4164c = i5;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i5 < -1 || i5 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }
}
