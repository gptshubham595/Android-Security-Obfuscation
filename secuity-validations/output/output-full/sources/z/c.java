package z;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3823f = 1;

    /* renamed from: g, reason: collision with root package name */
    public final Object f3824g;

    public c(Object[] objArr, int i4, int i5) {
        super(i4, i5);
        this.f3824g = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f3823f) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f3824g;
                int i4 = this.f3821d;
                this.f3821d = i4 + 1;
                return objArr[i4];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f3821d++;
                return this.f3824g;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f3823f) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f3824g;
                int i4 = this.f3821d - 1;
                this.f3821d = i4;
                return objArr[i4];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f3821d--;
                return this.f3824g;
        }
    }

    public c(int i4, Object obj) {
        super(i4, 1);
        this.f3824g = obj;
    }
}
