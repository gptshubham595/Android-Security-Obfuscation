package h2;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import e2.j;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f2434a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2435b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2436c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f2437d;

        /* renamed from: e, reason: collision with root package name */
        private final String f2438e;

        /* renamed from: f, reason: collision with root package name */
        private final int f2439f;

        public b(Uri uri, int i5, int i6, boolean z4, int i7) {
            this(uri, i5, i6, z4, null, i7);
        }

        static b a(Uri uri, int i5, int i6, boolean z4, int i7) {
            return new b(uri, i5, i6, z4, i7);
        }

        public int b() {
            return this.f2439f;
        }

        public String c() {
            if (i()) {
                return this.f2434a.getAuthority();
            }
            return null;
        }

        public int d() {
            return this.f2435b;
        }

        public Uri e() {
            return this.f2434a;
        }

        public String f() {
            return this.f2438e;
        }

        public int g() {
            return this.f2436c;
        }

        public boolean h() {
            return this.f2437d;
        }

        public boolean i() {
            return Objects.equals(this.f2434a.getScheme(), "systemfont");
        }

        public b(Uri uri, int i5, int i6, boolean z4, String str, int i7) {
            this.f2434a = (Uri) j2.c.c(uri);
            this.f2435b = i5;
            this.f2436c = i6;
            this.f2437d = z4;
            this.f2438e = str;
            this.f2439f = i7;
        }

        public b(String str, String str2) {
            this.f2434a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f2435b = 0;
            this.f2436c = 400;
            this.f2437d = false;
            this.f2438e = str2;
            this.f2439f = 0;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return j.a(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, c cVar) {
        return h2.b.e(context, e.a(new Object[]{cVar}), cancellationSignal);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f2432a;

        /* renamed from: b, reason: collision with root package name */
        private final List f2433b;

        public a(int i5, b[] bVarArr) {
            this.f2432a = i5;
            this.f2433b = Collections.singletonList(bVarArr);
        }

        static a a(int i5, List list) {
            return new a(i5, list);
        }

        static a b(int i5, b[] bVarArr) {
            return new a(i5, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f2433b.get(0);
        }

        public int d() {
            return this.f2432a;
        }

        a(int i5, List list) {
            this.f2432a = i5;
            this.f2433b = list;
        }
    }
}
