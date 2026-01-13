package z0;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3875a;

    /* renamed from: b, reason: collision with root package name */
    public final j f3876b;

    /* renamed from: c, reason: collision with root package name */
    public final j f3877c;

    /* renamed from: d, reason: collision with root package name */
    public final j f3878d;

    /* renamed from: e, reason: collision with root package name */
    public final j f3879e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f3880f;

    public k(String str) {
        this.f3875a = 1;
        this.f3880f = str;
        this.f3876b = new j(1, null);
        this.f3877c = new j(0, null);
        this.f3878d = new j(1, null);
        this.f3879e = new j(0, null);
    }

    public final j a() {
        switch (this.f3875a) {
        }
        return this.f3879e;
    }

    public final j b() {
        switch (this.f3875a) {
        }
        return this.f3876b;
    }

    public final j c() {
        switch (this.f3875a) {
        }
        return this.f3878d;
    }

    public final j d() {
        switch (this.f3875a) {
        }
        return this.f3877c;
    }

    public final String toString() {
        switch (this.f3875a) {
            case 0:
                k[] kVarArr = (k[]) this.f3880f;
                p3.g.e(kVarArr, "<this>");
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "innermostOf(");
                int i4 = 0;
                for (k kVar : kVarArr) {
                    i4++;
                    if (i4 > 1) {
                        sb.append((CharSequence) ", ");
                    }
                    o1.b.e(sb, kVar, null);
                }
                sb.append((CharSequence) ")");
                String string = sb.toString();
                p3.g.d(string, "toString(...)");
                return string;
            default:
                String str = (String) this.f3880f;
                if (str == null) {
                    return super.toString();
                }
                return "RectRulers(" + str + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(k[] kVarArr) {
        this.f3875a = 0;
        this.f3880f = kVarArr;
        int length = kVarArr.length;
        j[] jVarArr = new j[length];
        for (int i4 = 0; i4 < length; i4++) {
            jVarArr[i4] = ((k[]) this.f3880f)[i4].b();
        }
        this.f3876b = new j(1, new n0(jVarArr, 0));
        int length2 = ((k[]) this.f3880f).length;
        j[] jVarArr2 = new j[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            jVarArr2[i5] = ((k[]) this.f3880f)[i5].d();
        }
        this.f3877c = new j(0, new i(jVarArr2, 0));
        int length3 = ((k[]) this.f3880f).length;
        j[] jVarArr3 = new j[length3];
        for (int i6 = 0; i6 < length3; i6++) {
            jVarArr3[i6] = ((k[]) this.f3880f)[i6].c();
        }
        this.f3878d = new j(1, new n0(jVarArr3, 1));
        int length4 = ((k[]) this.f3880f).length;
        j[] jVarArr4 = new j[length4];
        for (int i7 = 0; i7 < length4; i7++) {
            jVarArr4[i7] = ((k[]) this.f3880f)[i7].a();
        }
        this.f3879e = new j(0, new i(jVarArr4, 1));
    }
}
