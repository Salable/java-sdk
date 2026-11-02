package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. If currency is not provided and all line items have the same default currency, the cart will use Geolocation.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CreateCartRequestSchemaCurrency implements ValuedEnum {
    USD("USD"),
    AED("AED"),
    AFN("AFN"),
    ALL("ALL"),
    AMD("AMD"),
    ANG("ANG"),
    AOA("AOA"),
    ARS("ARS"),
    AUD("AUD"),
    AWG("AWG"),
    AZN("AZN"),
    BAM("BAM"),
    BBD("BBD"),
    BDT("BDT"),
    BGN("BGN"),
    BIF("BIF"),
    BMD("BMD"),
    BND("BND"),
    BOB("BOB"),
    BRL("BRL"),
    BSD("BSD"),
    BWP("BWP"),
    BYN("BYN"),
    BZD("BZD"),
    CAD("CAD"),
    CDF("CDF"),
    CHF("CHF"),
    CLP("CLP"),
    CNY("CNY"),
    COP("COP"),
    CRC("CRC"),
    CVE("CVE"),
    CZK("CZK"),
    DJF("DJF"),
    DKK("DKK"),
    DOP("DOP"),
    DZD("DZD"),
    EGP("EGP"),
    ETB("ETB"),
    EUR("EUR"),
    FJD("FJD"),
    FKP("FKP"),
    GBP("GBP"),
    GEL("GEL"),
    GIP("GIP"),
    GMD("GMD"),
    GNF("GNF"),
    GTQ("GTQ"),
    GYD("GYD"),
    HKD("HKD"),
    HNL("HNL"),
    HTG("HTG"),
    HUF("HUF"),
    IDR("IDR"),
    ILS("ILS"),
    INR("INR"),
    ISK("ISK"),
    JMD("JMD"),
    JPY("JPY"),
    KES("KES"),
    KGS("KGS"),
    KHR("KHR"),
    KMF("KMF"),
    KRW("KRW"),
    KYD("KYD"),
    KZT("KZT"),
    LAK("LAK"),
    LBP("LBP"),
    LKR("LKR"),
    LRD("LRD"),
    LSL("LSL"),
    MAD("MAD"),
    MDL("MDL"),
    MGA("MGA"),
    MKD("MKD"),
    MMK("MMK"),
    MNT("MNT"),
    MOP("MOP"),
    MUR("MUR"),
    MVR("MVR"),
    MWK("MWK"),
    MXN("MXN"),
    MYR("MYR"),
    MZN("MZN"),
    NAD("NAD"),
    NGN("NGN"),
    NIO("NIO"),
    NOK("NOK"),
    NPR("NPR"),
    NZD("NZD"),
    PAB("PAB"),
    PEN("PEN"),
    PGK("PGK"),
    PHP("PHP"),
    PKR("PKR"),
    PLN("PLN"),
    PYG("PYG"),
    QAR("QAR"),
    RON("RON"),
    RSD("RSD"),
    RUB("RUB"),
    RWF("RWF"),
    SAR("SAR"),
    SBD("SBD"),
    SCR("SCR"),
    SEK("SEK"),
    SGD("SGD"),
    SHP("SHP"),
    SLE("SLE"),
    SOS("SOS"),
    SRD("SRD"),
    STD("STD"),
    SZL("SZL"),
    THB("THB"),
    TJS("TJS"),
    TOP("TOP"),
    TRY("TRY"),
    TTD("TTD"),
    TWD("TWD"),
    TZS("TZS"),
    UAH("UAH"),
    UGX("UGX"),
    UYU("UYU"),
    UZS("UZS"),
    VND("VND"),
    VUV("VUV"),
    WST("WST"),
    XAF("XAF"),
    XCD("XCD"),
    XCG("XCG"),
    XOF("XOF"),
    XPF("XPF"),
    YER("YER"),
    ZAR("ZAR"),
    ZMW("ZMW"),
    BHD("BHD"),
    KWD("KWD"),
    OMR("OMR");
    public final String value;
    CreateCartRequestSchemaCurrency(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CreateCartRequestSchemaCurrency forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "USD": return USD;
            case "AED": return AED;
            case "AFN": return AFN;
            case "ALL": return ALL;
            case "AMD": return AMD;
            case "ANG": return ANG;
            case "AOA": return AOA;
            case "ARS": return ARS;
            case "AUD": return AUD;
            case "AWG": return AWG;
            case "AZN": return AZN;
            case "BAM": return BAM;
            case "BBD": return BBD;
            case "BDT": return BDT;
            case "BGN": return BGN;
            case "BIF": return BIF;
            case "BMD": return BMD;
            case "BND": return BND;
            case "BOB": return BOB;
            case "BRL": return BRL;
            case "BSD": return BSD;
            case "BWP": return BWP;
            case "BYN": return BYN;
            case "BZD": return BZD;
            case "CAD": return CAD;
            case "CDF": return CDF;
            case "CHF": return CHF;
            case "CLP": return CLP;
            case "CNY": return CNY;
            case "COP": return COP;
            case "CRC": return CRC;
            case "CVE": return CVE;
            case "CZK": return CZK;
            case "DJF": return DJF;
            case "DKK": return DKK;
            case "DOP": return DOP;
            case "DZD": return DZD;
            case "EGP": return EGP;
            case "ETB": return ETB;
            case "EUR": return EUR;
            case "FJD": return FJD;
            case "FKP": return FKP;
            case "GBP": return GBP;
            case "GEL": return GEL;
            case "GIP": return GIP;
            case "GMD": return GMD;
            case "GNF": return GNF;
            case "GTQ": return GTQ;
            case "GYD": return GYD;
            case "HKD": return HKD;
            case "HNL": return HNL;
            case "HTG": return HTG;
            case "HUF": return HUF;
            case "IDR": return IDR;
            case "ILS": return ILS;
            case "INR": return INR;
            case "ISK": return ISK;
            case "JMD": return JMD;
            case "JPY": return JPY;
            case "KES": return KES;
            case "KGS": return KGS;
            case "KHR": return KHR;
            case "KMF": return KMF;
            case "KRW": return KRW;
            case "KYD": return KYD;
            case "KZT": return KZT;
            case "LAK": return LAK;
            case "LBP": return LBP;
            case "LKR": return LKR;
            case "LRD": return LRD;
            case "LSL": return LSL;
            case "MAD": return MAD;
            case "MDL": return MDL;
            case "MGA": return MGA;
            case "MKD": return MKD;
            case "MMK": return MMK;
            case "MNT": return MNT;
            case "MOP": return MOP;
            case "MUR": return MUR;
            case "MVR": return MVR;
            case "MWK": return MWK;
            case "MXN": return MXN;
            case "MYR": return MYR;
            case "MZN": return MZN;
            case "NAD": return NAD;
            case "NGN": return NGN;
            case "NIO": return NIO;
            case "NOK": return NOK;
            case "NPR": return NPR;
            case "NZD": return NZD;
            case "PAB": return PAB;
            case "PEN": return PEN;
            case "PGK": return PGK;
            case "PHP": return PHP;
            case "PKR": return PKR;
            case "PLN": return PLN;
            case "PYG": return PYG;
            case "QAR": return QAR;
            case "RON": return RON;
            case "RSD": return RSD;
            case "RUB": return RUB;
            case "RWF": return RWF;
            case "SAR": return SAR;
            case "SBD": return SBD;
            case "SCR": return SCR;
            case "SEK": return SEK;
            case "SGD": return SGD;
            case "SHP": return SHP;
            case "SLE": return SLE;
            case "SOS": return SOS;
            case "SRD": return SRD;
            case "STD": return STD;
            case "SZL": return SZL;
            case "THB": return THB;
            case "TJS": return TJS;
            case "TOP": return TOP;
            case "TRY": return TRY;
            case "TTD": return TTD;
            case "TWD": return TWD;
            case "TZS": return TZS;
            case "UAH": return UAH;
            case "UGX": return UGX;
            case "UYU": return UYU;
            case "UZS": return UZS;
            case "VND": return VND;
            case "VUV": return VUV;
            case "WST": return WST;
            case "XAF": return XAF;
            case "XCD": return XCD;
            case "XCG": return XCG;
            case "XOF": return XOF;
            case "XPF": return XPF;
            case "YER": return YER;
            case "ZAR": return ZAR;
            case "ZMW": return ZMW;
            case "BHD": return BHD;
            case "KWD": return KWD;
            case "OMR": return OMR;
            default: return null;
        }
    }
}
