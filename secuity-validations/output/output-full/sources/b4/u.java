package b4;

import android.text.TextUtils;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u implements m2.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f634d;

    /* renamed from: e, reason: collision with root package name */
    public final String f635e;

    public /* synthetic */ u(String str, int i4) {
        this.f634d = i4;
        this.f635e = str;
    }

    @Override // m2.p
    public boolean f(CharSequence charSequence, int i4, int i5, m2.u uVar) {
        if (!TextUtils.equals(charSequence.subSequence(i4, i5), this.f635e)) {
            return true;
        }
        uVar.f2235c = (uVar.f2235c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f634d) {
            case 0:
                return "<" + this.f635e + '>';
            default:
                return super.toString();
        }
    }

    @Override // m2.p
    public Object b() {
        return this;
    }
}
