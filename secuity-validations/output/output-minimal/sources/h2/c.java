package h2;

import android.util.Base64;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f2424a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2425b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2426c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2427d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2428e;

    /* renamed from: f, reason: collision with root package name */
    private final String f2429f;

    /* renamed from: g, reason: collision with root package name */
    private final String f2430g;

    /* renamed from: h, reason: collision with root package name */
    private final String f2431h;

    public c(String str, String str2, String str3, List list) {
        this(str, str2, str3, list, null, null);
    }

    private String a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public List b() {
        return this.f2427d;
    }

    public int c() {
        return this.f2428e;
    }

    public String d() {
        return this.f2424a;
    }

    public String e() {
        return this.f2425b;
    }

    public String f() {
        return this.f2426c;
    }

    public String g() {
        return this.f2429f;
    }

    public String h() {
        return this.f2430g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2424a + ", mProviderPackage: " + this.f2425b + ", mQuery: " + this.f2426c + ", mSystemFont: " + this.f2429f + ", mVariationSettings: " + this.f2430g + ", mCertificates:");
        for (int i5 = 0; i5 < this.f2427d.size(); i5++) {
            sb.append(" [");
            List list = (List) this.f2427d.get(i5);
            for (int i6 = 0; i6 < list.size(); i6++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i6), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f2428e);
        return sb.toString();
    }

    public c(String str, String str2, String str3, List list, String str4, String str5) {
        this.f2424a = (String) j2.c.c(str);
        this.f2425b = (String) j2.c.c(str2);
        this.f2426c = (String) j2.c.c(str3);
        this.f2427d = (List) j2.c.c(list);
        this.f2428e = 0;
        this.f2429f = str4;
        this.f2430g = str5;
        this.f2431h = a(str, str2, str3, str4, str5);
    }
}
