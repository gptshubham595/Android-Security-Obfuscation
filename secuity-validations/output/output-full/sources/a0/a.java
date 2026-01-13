package a0;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class a implements Map.Entry, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f0d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f2f;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f0d = i4;
        this.f1e = obj;
        this.f2f = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f0d) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && p3.g.a(entry.getKey(), this.f1e) && p3.g.a(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f0d) {
        }
        return this.f1e;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f0d) {
        }
        return this.f2f;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.f0d) {
            case 0:
                Object obj = this.f1e;
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return (value != null ? value.hashCode() : 0) ^ iHashCode;
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f0d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.f0d) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(this.f1e);
                sb.append('=');
                sb.append(getValue());
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
