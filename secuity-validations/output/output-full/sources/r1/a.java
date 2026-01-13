package r1;

import java.util.Locale;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Locale f2648a;

    public a(Locale locale) {
        this.f2648a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return g.a(this.f2648a.toLanguageTag(), ((a) obj).f2648a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f2648a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f2648a.toLanguageTag();
    }
}
