package com.github.tomoorefr.api_catalog_pricing.application.cart;

import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.CartLineDto;
import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.CartRequest;
import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.InvoiceDto;
import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.InvoiceLineDto;
import com.github.tomoorefr.api_catalog_pricing.application.product.ProductService;
import com.github.tomoorefr.api_catalog_pricing.domain.cart.model.Cart;
import com.github.tomoorefr.api_catalog_pricing.domain.cart.model.CartLine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private static final Logger logger = LoggerFactory.getLogger(CartService.class);

    private final ProductService productService;

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public InvoiceDto calculateInvoice(CartRequest cartRequest) {
        logger.info("Starting invoice calculation for {} items", cartRequest.items().size());

        final var cart = new Cart();
        final List<InvoiceLineDto> invoiceLineDtoList = new ArrayList<>();

        for (CartLineDto cartLineDto : cartRequest.items()) {
            logger.info("Processing product ID {} with quantity {}",
                    cartLineDto.productId(), cartLineDto.quantity());
            var cartItemResult = buildCartItem(cartLineDto);
            cart.addItem(cartItemResult.cartLine());
            invoiceLineDtoList.add(cartItemResult.invoiceLineDto());
        }

        logger.info("Invoice calculation completed - Total excl. tax: {}, Total incl. tax: {}",
                    cart.getTotalExclTax(), cart.getTotalInclTax());

        return new InvoiceDto(invoiceLineDtoList, cart.getTotalExclTax(), cart.getTotalInclTax(), cart.getTotalInclTax().subtract(cart.getTotalExclTax()));
    }

    private CartItemResult buildCartItem(CartLineDto cartLineDto) {
        var product = productService.getDomainProductById(cartLineDto.productId());

        var cartLine = new CartLine(
                product.getProductId(),
                cartLineDto.quantity(),
                product.getPriceExclTax(),
                product.computePriceInclTax()
        );

        var invoiceLineDto = new InvoiceLineDto(
                product.getProductId(),
                product.getLabel(),
                cartLineDto.quantity(),
                product.getPriceExclTax(),
                product.computePriceInclTax(),
                cartLine.computeTotalExclTax(),
                cartLine.computeTotalInclTax()
        );

        return new CartItemResult(cartLine, invoiceLineDto);
    }

    private record CartItemResult(CartLine cartLine, InvoiceLineDto invoiceLineDto) {}

}
