package service;

import dal.AccessoriesDaoImpl;
import dao.AccessoriesDao;
import dto.AccessoriesDto;
import dto.ProductDto;
import entity.Accessories;

public class AccessoriesServiceImpl implements AccessoriesService {
    private ProductService productService = new ProductServiceImpl();
    private AccessoriesDao accessoriesDao = new AccessoriesDaoImpl();

    @Override
    public void add(AccessoriesDto accessoriesDto) {
        Accessories accessories = new Accessories();
        accessories.setName(accessoriesDto.getProductDto().getName());
        accessories.setPrice(accessoriesDto.getProductDto().getPrice());
        accessories.setDefective(accessoriesDto.getProductDto().getDefective());
        accessories.setProductBrand(accessoriesDto.getProductDto().getProductBrand());
        accessories.setProductType(accessoriesDto.getProductDto().getProductType());
        accessories.setWarranty(accessoriesDto.getProductDto().getWarranty());
        accessories.setQuantity(accessoriesDto.getProductDto().getQuantity());
        accessories.setCompatibleWith(accessoriesDto.getCompatibleWith());
        accessories.setConnectorType(accessoriesDto.getConnectorType());
        accessories.setPortCount(accessoriesDto.getPortCount());
        accessoriesDao.insert(accessories);
    }

    @Override
    public void update(Long id, AccessoriesDto accessoriesDto) {
        ProductDto check = productService.searchById(id);
        if (check == null) {
            System.out.println("No product found with this id: " + id);
            return;
        }
        Accessories accessories = new Accessories();
        accessories.setName(accessoriesDto.getProductDto().getName());
        accessories.setPrice(accessoriesDto.getProductDto().getPrice());
        accessories.setDefective(accessoriesDto.getProductDto().getDefective());
        accessories.setProductBrand(accessoriesDto.getProductDto().getProductBrand());
        accessories.setProductType(accessoriesDto.getProductDto().getProductType());
        accessories.setWarranty(accessoriesDto.getProductDto().getWarranty());
        accessories.setQuantity(accessoriesDto.getProductDto().getQuantity());
        accessories.setCompatibleWith(accessoriesDto.getCompatibleWith());
        accessories.setConnectorType(accessoriesDto.getConnectorType());
        accessories.setPortCount(accessoriesDto.getPortCount());
        accessoriesDao.update(accessories);
    }
}
