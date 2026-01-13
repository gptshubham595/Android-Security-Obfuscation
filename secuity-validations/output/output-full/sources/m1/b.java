package m1;

import java.text.CharacterIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements CharacterIterator {

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f2150d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2151e;

    /* renamed from: f, reason: collision with root package name */
    public int f2152f = 0;

    public b(CharSequence charSequence, int i4) {
        this.f2150d = charSequence;
        this.f2151e = i4;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i4 = this.f2152f;
        if (i4 == this.f2151e) {
            return (char) 65535;
        }
        return this.f2150d.charAt(i4);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f2152f = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f2151e;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f2152f;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i4 = this.f2151e;
        if (i4 == 0) {
            this.f2152f = i4;
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f2152f = i5;
        return this.f2150d.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i4 = this.f2152f + 1;
        this.f2152f = i4;
        int i5 = this.f2151e;
        if (i4 < i5) {
            return this.f2150d.charAt(i4);
        }
        this.f2152f = i5;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i4 = this.f2152f;
        if (i4 <= 0) {
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f2152f = i5;
        return this.f2150d.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i4) {
        if (i4 > this.f2151e || i4 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f2152f = i4;
        return current();
    }
}
