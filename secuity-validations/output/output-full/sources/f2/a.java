package f2;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f1250a;

    /* renamed from: b, reason: collision with root package name */
    public String f1251b;

    /* renamed from: c, reason: collision with root package name */
    public List f1252c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f1250a, aVar.f1250a) && Objects.equals(this.f1251b, aVar.f1251b) && Objects.equals(this.f1252c, aVar.f1252c);
    }

    public final int hashCode() {
        return Objects.hash(this.f1250a, this.f1251b, this.f1252c);
    }
}
